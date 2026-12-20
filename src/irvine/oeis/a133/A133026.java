package irvine.oeis.a133;

import irvine.oeis.a000.A000215;

/**
 * A133026 Concatenation of next n Fermat numbers A000215.
 * @author Georg Fischer
 */
public class A133026 extends A133013 {

  /** Construct the sequence. */
  public A133026() {
    super(1, new A000215(), 10);
  }
}
