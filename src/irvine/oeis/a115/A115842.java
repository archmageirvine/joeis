package irvine.oeis.a115;

import irvine.oeis.a079.A079000;

/**
 * A115842 Self-describing sequence. The n-th integer of the sequence indicates how many integers of the sequence are strictly &lt; 8n.
 * @author Gregory Morse
 */
public class A115842 extends A079000 {

  /** Construct the sequence. */
  public A115842() {
    // The first term in the block starting at 8n has zero-based index a(n).
    super(0, 1, 1, n -> n.mod(8) == 0);
    setOffset(1);
  }
}
