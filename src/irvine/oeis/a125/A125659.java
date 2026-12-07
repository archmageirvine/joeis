package irvine.oeis.a125;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A125659 Central terms of triangle A125653, in which column k equals the eigensequence of the matrix power A125653^k: a(n) = A125653(2n,n) for n&gt;=0.
 * A125653^k: a(n) = A125653(2n,n) for n&gt;=0.
 * @author Gregory Morse
 */
public class A125659 extends TriangleSelector {

  /** Construct the sequence. */
  public A125659() {
    super(0, new A125653(), 0, n -> new int[] {2 * n, n});
  }
}
