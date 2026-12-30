package irvine.oeis.a201;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A201013 Triangular array read by rows: T(n,k) is the number of 2-regular labeled graphs on n nodes that have exactly k connected components (cycles); n&gt;=3, 1&lt;=k&lt;=floor(n/3).
 * @author Gregory Morse
 */
public class A201013 extends LabeledComponentTriangle {

  /** Construct the sequence. */
  public A201013() {
    super(3, 3, new LambdaSequence(3, n -> Functions.FACTORIAL.z(n - 1).divide2()));
  }
}
