package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.oeis.a190.A190918;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A377586 Numbers of directed Hamiltonian paths in the complete 4-partite graph K_{n,n,n,n}.
 * @author Gregory Morse
 */
public class A377586 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A377586() {
    super(1, new A190918(), (n, v) -> Functions.FACTORIAL.z(n).pow(4).multiply(24).multiply(v));
  }
}
