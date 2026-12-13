package irvine.oeis.a252;

import irvine.oeis.TripleColorOrbitArray;
import irvine.oeis.TripleColorOrbitArray.Colors;

/**
 * A252904 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every consecutive three elements in every row and column having exactly two distinct values, and new values 0 upwards introduced in row major order.
 * @author Gregory Morse
 */
public class A252904 extends TripleColorOrbitArray {

  /** Construct the sequence. */
  public A252904() {
    super(4, Colors.TWO, Colors.TWO, Colors.ANY, Colors.ANY);
  }
}
