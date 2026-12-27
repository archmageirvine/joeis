package irvine.oeis.a230;

import irvine.oeis.Combiner;

/**
 * A230414 Inverse function for injection A219650.
 * @author Gregory Morse
 */
public class A230414 extends Combiner {

  /** Construct the sequence. */
  public A230414() {
    super(0, new A230412(), new A230413(), MULTIPLY);
  }
}
