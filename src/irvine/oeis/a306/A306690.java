package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001318;

/**
 * A306690 Number of ways to write n as u^4 + (v*(v+1)/2)^2 + (x*(3x+1)/2)^2 + (y*(5y+1)/2)^2 + (z*(9z+1)/2)^2, where u and v are nonnegative integers and x,y,z are integers.
 * @author Gregory Morse
 */
public class A306690 extends SumRepresentationSequence {

  private static final A001318 PENTAGONAL = new A001318();

  /** Construct the sequence. */
  public A306690() {
    super(0,
      k -> k.pow(4),
      k -> Functions.TRIANGULAR.z(k).square(),
      k -> PENTAGONAL.a(k).square(),
      k -> {
        final Z m = k.add(1).divide2();
        return m.multiply(m.multiply(5).add(k.isEven() ? 1 : -1)).divide2().square();
      },
      k -> {
        final Z m = k.add(1).divide2();
        return m.multiply(m.multiply(9).add(k.isEven() ? 1 : -1)).divide2().square();
      });
  }
}
