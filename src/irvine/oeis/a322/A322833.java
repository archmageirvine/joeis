package irvine.oeis.a322;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A322833 Squarefree MM-numbers of strict uniform regular multiset multisystems. Squarefree numbers whose prime indices all have the same number of prime factors counted with multiplicity, and such that the product of the same prime indices is a power of a squarefree number.
 * @author Gregory Morse
 */
public class A322833 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A322833() {
    super(true, p -> distinct(p) && Arrays.stream(p).map(k -> Functions.BIG_OMEGA.i(k)).distinct().count() == 1 && new PrimeIndexPartition(Z.valueOf(product(p))).uniform());
  }
}
