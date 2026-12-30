package irvine.oeis.a257;

import irvine.oeis.FilterPositionSequence;

/**
 * A257509 Numbers n for which A257265(n) = 2; numbers for which the nearest descendant leaf in the binary beanstalk is two edges away.
 * @author Gregory Morse
 */
public class A257509 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257509() {
    super(1, 0, new A257265(), 2);
  }
}
