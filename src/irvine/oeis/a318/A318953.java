package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318953 Maximum Heinz number of a strict factorization of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A318953 extends LambdaSequence {

  protected A318953(final boolean shifted) {
    super(1, n -> FactorizationProfile.reduce(Z.valueOf(n), parts -> {
      Z product = Z.ONE;
      Z prev = Z.ZERO;
      for (final Z d : parts) {
        if (d.equals(prev)) {
          // Ignore repeated factors by returning the weight of the singleton.
          return Functions.PRIME.z(shifted ? n - 1 : n);
        }
        product = product.multiply(Functions.PRIME.z(shifted ? d.subtract(1) : d));
        prev = d;
      }
      return product;
    }, shifted ? Z::min : Z::max));
  }

  /** Construct the sequence. */
  public A318953() {
    this(false);
  }
}
