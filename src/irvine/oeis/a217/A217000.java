package irvine.oeis.a217;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A217000 Triangular numbers of the form 2p-1 where p is prime.
 * @author Gregory Morse
 */
public class A217000 extends FilterSequence {

  /** Construct the sequence. */
  public A217000() {
    super(1, new A000217(), n -> n.isOdd() && n.add(1).divide2().isProbablePrime());
  }
}
