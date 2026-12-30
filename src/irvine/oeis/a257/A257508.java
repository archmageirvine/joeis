package irvine.oeis.a257;

import irvine.oeis.FilterPositionSequence;

/**
 * A257508 Next-to-leaf vertices in binary beanstalk; Numbers n for which A257265(n) = 1.
 * @author Gregory Morse
 */
public class A257508 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257508() {
    super(1, 0, new A257265(), 1);
  }
}
