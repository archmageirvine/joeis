package irvine.oeis.a144;

import irvine.oeis.a055.A055615;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144029 Eigentriangle by rows, A055615(n-k+1)*A144028(k-1); 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A144029 extends Eigentriangle {

  /** Construct the sequence. */
  public A144029() {
    super(1, new A055615(), Input.COLUMN);
  }
}
