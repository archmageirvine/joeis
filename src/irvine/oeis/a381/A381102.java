package irvine.oeis.a381;

import irvine.oeis.triangle.OrderedColoredGraphTriangle;

/**
 * A381102 Irregular triangle read by rows.  For each j, 1&lt;=j&lt;=n properly color the vertices of a labeled graph on [n] using each of the first j colors in the color set {c1&lt;c2&lt;...&lt;cn}.  Orient the edges according to the strict order on the colors. T(n,k) is the number of such directed graphs containing k descents, n&gt;=0, 0&lt;=k&lt;=binomial(n,2).
 * @author Gregory Morse
 */
public class A381102 extends OrderedColoredGraphTriangle {
  /** Construct the sequence. */
  public A381102() {
    super(Mode.ALL);
  }
}
