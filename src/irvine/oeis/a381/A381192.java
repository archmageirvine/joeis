package irvine.oeis.a381;

import irvine.oeis.triangle.OrderedColoredGraphTriangle;

/**
 * A381192 Irregular triangle read by rows. Properly color the vertices of a simple labeled graph on [n] using exactly n colors c_1&lt;c_2&lt;...&lt;c_n (in other words, use each color exactly once). Orient the edges according to the strict order on the colors. T(n,k) is the number of such graphs with exactly k descents, n&gt;=0, 0&lt;=k&lt;=binomial(n,2).
 * @author Gregory Morse
 */
public class A381192 extends OrderedColoredGraphTriangle {
  /** Construct the sequence. */
  public A381192() {
    super(Mode.DISTINCT);
  }
}
