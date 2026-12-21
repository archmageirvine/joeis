package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A231086 Initial members of abundant twins, i.e., values of k such that (k, k+2) are both abundant numbers.
 * @author Gregory Morse
 */
public class A231086 extends FilterSequence {

  /** Construct the sequence. */
  public A231086() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.SIGMA1.z(n).compareTo(n.multiply(2)) > 0) && (Functions.SIGMA1.z(n.add(1)).compareTo(n
        .add(1).multiply(2)) < 0) && (Functions.SIGMA1.z(n.add(2)).compareTo(n.add(2).multiply(2)) > 0));
  }
}
