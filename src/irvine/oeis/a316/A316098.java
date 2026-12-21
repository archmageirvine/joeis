package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A316098 Abundant numbers that differ from the next abundant number by 4.
 * @author Gregory Morse
 */
public class A316098 extends FilterSequence {

  /** Construct the sequence. */
  public A316098() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.SIGMA.z(1, n).compareTo(n.multiply(2)) > 0) && (Functions.SIGMA.z(1, n.add(4))
        .compareTo(n.add(4).multiply(2)) > 0) && (!(Functions.SIGMA.z(1, n.add(1)).compareTo(n.add(1)
        .multiply(2)) > 0)) && (!(Functions.SIGMA.z(1, n.add(2)).compareTo(n.add(2)
        .multiply(2)) > 0)) && (!(Functions.SIGMA.z(1, n.add(3)).compareTo(n.add(3).multiply(2)) > 0)));
  }
}
