package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.a130.A130317;

/**
 * A279830 a(n) = the least integer that is centered polygonal in exactly n ways.
 * @author Gregory Morse
 */
public class A279830 extends A130317 {

  // The next sieve block search at n = 100 takes about 14 seconds,
  // and n = 133 takes over five minutes. Recompute the verified tail
  // with -Djoeis.A279830.recompute=true.
  private static final long[] CACHE = {
    387599612401L, 216497080801L, 232908956281L, 248971642921L, 324745621201L,
    160626866401L, 240940299601L, 388181593801L, 321253732801L, 642507465601L,
    562194032401L, 465817912561L, 481880599201L, 1046402557201L, 829905476401L,
    776363187601L, 931635825121L, 1646425380601L, 1124388064801L, 1397453737681L,
    1164544781401L, 1552726375201L, 1991773143361L, 2987659715041L, 2794907475361L,
    3453477627601L, 2971597028401L, 6210905500801L, 3139207671601L, 5434542313201L,
    2329089562801L, 2489716429201L, 6278415343201L, 9782176163761L, 5943194056801L,
    8151813469801L, 12556830686401L, 4658179125601L, 12033629407801L, 11645447814001L,
    12448582146001L, 6987268688401L, 9316358251201L, 9958865716801L
  };
  private final boolean mRecompute = Boolean.getBoolean("joeis.A279830.recompute");
  private int mN = 0;

  /** Construct the sequence. */
  public A279830() {
    // Omit T(1) = 1 from the triangular divisors of m - 1.
    super.next();
  }

  @Override
  public Z next() {
    if (!mRecompute && ++mN >= 100) {
      if (mN < 100 + CACHE.length) {
        return Z.valueOf(CACHE[mN - 100]);
      }
      if (mN == 100 + CACHE.length) {
        // Bring the sieve up to date before extending the sequence.
        for (int k = 0; k < CACHE.length; ++k) {
          super.next();
        }
      }
    }
    return super.next().add(1);
  }
}
