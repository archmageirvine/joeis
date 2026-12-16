package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a233.A233271;

/**
 * A257804 Positions of even numbers in A233271, the infinite trunk of inverted binary beanstalk.
 * @author Gregory Morse
 */
public class A257804 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257804() {
    super(0, 0, new A233271(), Z::isEven);
  }
}
