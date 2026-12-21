package irvine.oeis.a306;

import irvine.oeis.Combiner;
import irvine.oeis.SumRepresentationSequence;

/**
 * A306250 Number of ways to write n as x*(3x+1) + y*(3y-1) + z*(3z+2) + w*(3w-2), where x,y,z,w are nonnegative integers with x*y*z = 0.
 * @author Gregory Morse
 */
public class A306250 extends Combiner {

  private static SumRepresentationSequence representations(final int first) {
    return new SumRepresentationSequence(0,
      k -> k.add(first).multiply(k.add(first).multiply(3).add(1)),
      k -> k.add(first).multiply(k.add(first).multiply(3).subtract(1)),
      k -> k.add(first).multiply(k.add(first).multiply(3).add(2)),
      k -> k.multiply(k.multiply(3).subtract(2)));
  }

  /** Construct the sequence. */
  public A306250() {
    super(0, representations(0), representations(1), SUBTRACT);
  }
}
