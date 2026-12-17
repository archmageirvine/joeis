package irvine.oeis.a329;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a219.A219175;
import irvine.oeis.a322.A322592;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A329895 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A219175(i) = A219175(j) and A289625(i) = A289625(j) for all i, j.
 * @author Gregory Morse
 */
public class A329895 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A329895() {
    super(1, new A219175(), new LambdaSequence(1, A322592::unitGroupKey));
  }
}
