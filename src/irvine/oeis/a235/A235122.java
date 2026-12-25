package irvine.oeis.a235;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.MatulaTreeRows;

/**
 * A235122 The number of rooted trees that are isomorphic as trees to the rooted tree with Matula number n (n &gt;=1).
 * @author Gregory Morse
 */
public class A235122 extends LambdaSequence {

  /** Construct the sequence. */
  public A235122() {
    super(1, n -> Z.valueOf(MatulaTreeRows.reroot(new MatulaTree(n)).size()));
  }
}
