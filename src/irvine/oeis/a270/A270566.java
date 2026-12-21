package irvine.oeis.a270;

import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001318;

/**
 * A270566 Number of ordered ways to write n as x^4 + y*(3y+1)/2 + z*(7z+1)/2, where x, y and z are integers with x nonnegative.
 * @author Gregory Morse
 */
public class A270566 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A270566() {
    super(0, k -> k.pow(4), new A001318()::a, k -> k.add(1).divide2().multiply(7).add(k.isEven() ? 1 : -1).multiply(k.add(1).divide2()).divide2());
  }
}
