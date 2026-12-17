package irvine.oeis.a206;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206490 The eccentric connectivity index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A206490 extends LambdaSequence {

  /** Construct the sequence. */
  public A206490() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Z.valueOf(t.nodes().mapToLong(v -> (long) v.degree() * t.nodes().mapToInt(v::distance).max().getAsInt()).sum());
    });
  }
}
