package irvine.oeis.a115;

import irvine.oeis.a079.A079000;

/**
 * A115839 Self-describing sequence. The n-th integer of the sequence indicates how many integers of the sequence are strictly &lt; 5n.
 * @author Gregory Morse
 */
public class A115839 extends A079000 {

  /** Construct the sequence. */
  public A115839() {
    // The first term in the block starting at 5n has zero-based index a(n).
    super(0, 1, 1, n -> n.mod(5) == 0);
    setOffset(1);
  }
}
