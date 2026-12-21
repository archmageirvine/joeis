package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a048.A048996;

/**
 * A179313 Triangle T(n,k) read by rows: product of the compositorial weight of the k-th partition of n times A074664(.) applied to each part.
 * @author Gregory Morse
 */
public class A179313 extends Combiner {

  /** Construct the sequence. */
  public A179313() {
    super(0, new A179380(), new A048996(), Z::multiply);
  }
}
