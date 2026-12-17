package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206487 Number of ordered trees isomorphic (as rooted trees) to the rooted tree having Matula number n.
 * @author Gregory Morse
 */
public class A206487 extends LambdaSequence {

  /** Construct the sequence. */
  public A206487() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return t.nodes().map(v -> Functions.FACTORIAL.z(v.outdegree())).reduce(Z.ONE, Z::multiply).divide(t.symmetryFactor());
    });
  }
}
