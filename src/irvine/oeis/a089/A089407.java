package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A089407 Number of cycles in range [A014137(n-1)..A014138(n-1)] of permutation A089859/A089863.
 * @author Gregory Morse
 */
public class A089407 extends Sequence0 {

  private final A089408 mFixedSquare = new A089408();
  private long mN = -1;

  @Override
  public Z next() {
    final Z fixedSquare = mFixedSquare.next();
    if (++mN <= 1) {
      return Z.ONE;
    }
    // The local rule has order four; odd powers have the same fixed trees.
    final Z fixedOdd = (mN & 3) == 3 ? Functions.CATALAN.z((mN - 3) / 4) : Z.ZERO;
    return Functions.CATALAN.z(mN).add(fixedSquare).add(fixedOdd.multiply2()).divide(4);
  }
}
