package irvine.oeis.a272;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000578;

/**
 * A272826 Cubes whose digits are powers of 2.
 * @author Georg Fischer
 */
public class A272826 extends FilterSequence {

  /** Construct the sequence. */
  public A272826() {
    super(1, new A000578(), k -> k.toString().matches("[1248]+"));
  }
}
