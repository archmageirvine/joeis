package irvine.oeis.a112;

import irvine.oeis.Combiner;

/**
 * A112233 A112231(n) + A112232(n).
 * @author Gregory Morse
 */
public class A112233 extends Combiner {

  /** Construct the sequence. */
  public A112233() {
    super(1, new A112231(), new A112232(), ADD);
  }
}
