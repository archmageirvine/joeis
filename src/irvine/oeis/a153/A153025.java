package irvine.oeis.a153;

import irvine.oeis.FilterSequence;
import irvine.oeis.a046.A046034;

/**
 * A153025 Numbers n with property that n and n^2 use only prime digits.
 * @author Georg Fischer
 */
public class A153025 extends FilterSequence {

  /** Construct the sequence. */
  public A153025() {
    super(1, new A046034(), n -> n.square().toString().matches("[2357]+"));
  }
}
