package irvine.oeis.a230;

import irvine.oeis.Combiner;

/**
 * A230424 a(n) = largest natural number x such that x=n+A034968(x), or zero if no such number exists.
 * @author Gregory Morse
 */
public class A230424 extends Combiner {

  /** Construct the sequence. */
  public A230424() {
    super(0, new A230423(), new A230412(), ADD);
  }
}
