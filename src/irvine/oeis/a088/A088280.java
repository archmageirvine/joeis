package irvine.oeis.a088;

import irvine.oeis.FilterSequence;

/**
 * A088280 Noncomposites in A088279.
 * @author Georg Fischer
 */
public class A088280 extends FilterSequence {

  /** Construct the sequence. */
  public A088280() {
    super(0, new A088279(), k -> k.isOne() || k.isProbablePrime());
  }
}
