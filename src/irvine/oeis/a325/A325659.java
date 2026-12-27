package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325659 Smallest Brazilian composite in base n &gt;= 2 which can be represented as a string of three or more 1's in this base.
 * @author Gregory Morse
 */
public class A325659 extends LambdaSequence {

  /** Construct the sequence. */
  public A325659() {
    super(2, n -> {
      final Z b = Z.valueOf(n);
      final Z t = b.square().add(b).add(1);
      return t.isProbablePrime() ? t.multiply(b).add(1) : t;
    });
  }
}
