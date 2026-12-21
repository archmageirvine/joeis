package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A228382 Abundant numbers that differ from the next abundant number by 3.
 * @author Gregory Morse
 */
public class A228382 extends FilterSequence {

  /** Construct the sequence. */
  public A228382() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.SIGMA1.z(n).compareTo(n.multiply(2)) > 0) && (Functions.SIGMA1.z(n.add(1)).compareTo(n
        .add(1).multiply(2)) < 0) && (Functions.SIGMA1.z(n.add(2)).compareTo(n.add(2)
        .multiply(2)) < 0) && (Functions.SIGMA1.z(n.add(3)).compareTo(n.add(3).multiply(2)) > 0));
  }
}
