package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a233.A233271;

/**
 * A257803
 * @author Gregory Morse
 */
public class A257803 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257803() {
    super(1, 0, new A233271(), Z::isOdd);
  }
}
