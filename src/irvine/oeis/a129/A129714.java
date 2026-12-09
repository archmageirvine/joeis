package irvine.oeis.a129;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A129714 Triangle read by rows: T(n,k) is the number of Fibonacci binary words of length n and having k runs (0&lt;=k&lt;=n). A Fibonacci binary word is a binary word having no 00 subword. A run is a maximal sequence of consecutive identical letters.
 * @author Gregory Morse
 */
public class A129714 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A129714() {
    super(new long[] {1, -1, 2, 0, -1, 1}, new long[] {1, -1, 0, 0, 0, -1});
  }
}
