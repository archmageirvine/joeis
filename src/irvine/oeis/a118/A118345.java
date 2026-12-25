package irvine.oeis.a118;

import irvine.oeis.triangle.PendularTriangle;

/**
 * A118345 Pendular triangle, read by rows, where row n is formed from row n-1 by the recurrence: if n &gt; 2k, T(n,k) = T(n,n-k) + T(n-1,k), else T(n,k) = T(n,n-1-k) + 2*T(n-1,k), for n&gt;=k&gt;=0, with T(n,0) = 1 and T(n,n) = 0^n.
 * @author Gregory Morse
 */
public class A118345 extends PendularTriangle {

  /** Construct the sequence. */
  public A118345() {
    super(2);
  }
}
