package irvine.oeis.a097;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A097752 Least integer with each "mod 4 prime signature".
 * @author Gregory Morse
 */
public class A097752 extends Sequence1 {

  private final TreeSet<Z> mQueue = new TreeSet<>();

  /** Construct the sequence. */
  public A097752() {
    mQueue.add(Z.ONE);
  }

  @Override
  public Z next() {
    final Z n = mQueue.pollFirst();
    mQueue.add(n.multiply2());
    final FactorSequence fs = Jaguar.factor(n);
    // Within each residue class the exponents must be nonincreasing.
    for (final int residue : new int[] {1, 3}) {
      int prev = Integer.MAX_VALUE;
      for (Z p = Z.THREE; ; p = Functions.NEXT_PRIME.z(p)) {
        if (p.mod(4) == residue) {
          final int e = fs.getExponent(p);
          if (e < prev) {
            mQueue.add(n.multiply(p));
          }
          if (e == 0) {
            break;
          }
          prev = e;
        }
      }
    }
    return n;
  }
}
