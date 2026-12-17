package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196066 The reverse Wiener index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196066 extends LambdaSequence {

  /** Construct the sequence. */
  public A196066() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Z.valueOf((long) t.size() * (t.size() - 1) / 2 * t.diameter() - t.distances().asLongStream().sum());
    });
  }
}
