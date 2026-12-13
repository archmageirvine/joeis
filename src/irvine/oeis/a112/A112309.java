package irvine.oeis.a112;

import java.util.PrimitiveIterator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.Sequence1;

/**
 * A112309 Triangle read by rows: row n gives terms in lazy Fibonacci representation of n.
 * @author Gregory Morse
 */
public class A112309 extends Sequence1 {

  private PrimitiveIterator.OfInt mRow;
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    if (mRow == null || !mRow.hasNext()) {
      mN = mN.add(1);
      mRow = Zeckendorf.indices(Zeckendorf.dual(mN)).iterator();
    }
    return Functions.FIBONACCI.z(mRow.nextInt());
  }
}
