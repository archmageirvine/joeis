package irvine.oeis.a347;

import irvine.oeis.Combiner;
import irvine.oeis.a001.A001055;

/**
 * A347705 Number of factorizations of n with reverse-alternating product &gt; 1.
 * @author Gregory Morse
 */
public class A347705 extends Combiner {

  /** Construct the sequence. */
  public A347705() {
    super(1, new A001055(), new A347438(), SUBTRACT);
  }
}
