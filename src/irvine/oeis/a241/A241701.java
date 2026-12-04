package irvine.oeis.a241;

import irvine.oeis.CarlitzDescentSequence;

/**
 * A241701 Number T(n,k) of Carlitz compositions of n with exactly k descents; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=floor(n/3), read by rows.
 * 0&lt;=k&lt;=floor(n/3), read by rows.
 * @author Gregory Morse
 */
public class A241701 extends CarlitzDescentSequence {

  /** Construct the sequence. */
  public A241701() {
    super(0, -1);
  }
}
