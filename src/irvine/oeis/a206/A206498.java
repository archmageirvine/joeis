package irvine.oeis.a206;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206498 Number of quasipendant vertices in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A206498 extends LambdaSequence {

  /** Construct the sequence. */
  public A206498() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Z.valueOf(t.nodes().filter(v -> (v.parent() != null && v.parent().degree() == 1) || v.children().stream().anyMatch(c -> c.degree() == 1)).count());
    });
  }
}
