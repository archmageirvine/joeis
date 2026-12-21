package irvine.oeis.a144;

import irvine.oeis.a000.A000034;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144021 Eigentriangle by rows, T(n,k) = A000034(n-k+1)*A105476(k-1).
 * @author Gregory Morse
 */
public class A144021 extends Eigentriangle {

  /** Construct the sequence. */
  public A144021() {
    super(1, new A000034(), Input.COLUMN);
  }
}
