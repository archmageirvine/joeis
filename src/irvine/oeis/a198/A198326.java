package irvine.oeis.a198;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A198326 Sum of lengths of all directed paths in the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A198326 extends LambdaSequence {

  /** Construct the sequence. */
  public A198326() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().mapToLong(v -> (long) v.level() * (v.level() + 1) / 2).sum()));
  }
}
