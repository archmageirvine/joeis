package irvine.oeis.a322;

import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A322554 Numbers whose product of prime indices is a power of a squarefree number (A072774).
 * @author Gregory Morse
 */
public class A322554 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A322554() {
    super(true, p -> new PrimeIndexPartition(Z.valueOf(product(p))).uniform());
  }
}
