package irvine.oeis.a115;

import irvine.oeis.a079.A079000;

/**
 * A115838 Self-describing sequence. The n-th integer of the sequence indicates how many integers of the sequence are strictly &lt; 4n.
 * @author Gregory Morse
 */
public class A115838 extends A079000 {

  /** Construct the sequence. */
  public A115838() {
    // The first term in the block starting at 4n has zero-based index a(n).
    super(0, 1, 1, n -> n.mod(4) == 0);
    setOffset(1);
  }
}
