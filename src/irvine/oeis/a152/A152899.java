package irvine.oeis.a152;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A152899 Triangular numbers t such that (t-1)/2, (t+1)/2, 2t-1 or 2t+1 is prime.
 * @author Gregory Morse
 */
public class A152899 extends FilterSequence {

  /** Construct the sequence. */
  public A152899() {
    super(1, new A000217(), n -> n.multiply2().subtract(1).isProbablePrime() || n.multiply2().add(1).isProbablePrime()
      || (n.isOdd() && (n.subtract(1).divide2().isProbablePrime() || n.add(1).divide2().isProbablePrime())));
  }
}
