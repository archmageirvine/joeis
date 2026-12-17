package irvine.oeis.a238;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238413 The irregularity of the rooted tree with Matula number n (n.&gt;=2).
 * @author Gregory Morse
 */
public class A238413 extends LambdaSequence {

  /** Construct the sequence. */
  public A238413() {
    super(2, n -> Z.valueOf(new MatulaTree(n).nodes().skip(1).mapToLong(v -> Math.abs(v.degree() - v.parent().degree())).sum()));
  }
}
