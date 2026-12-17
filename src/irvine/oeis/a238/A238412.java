package irvine.oeis.a238;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238412 The multiplicative sum Zagreb index of the rooted tree with Matula number n (n &gt;= 2).
 * @author Gregory Morse
 */
public class A238412 extends LambdaSequence {

  /** Construct the sequence. */
  public A238412() {
    super(2, n -> new MatulaTree(n).nodes().skip(1).map(v -> Z.valueOf(v.degree() + v.parent().degree())).reduce(Z.ONE, Z::multiply));
  }
}
