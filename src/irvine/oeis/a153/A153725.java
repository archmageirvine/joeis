package irvine.oeis.a153;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A153725 Least number m such that floor((3^n-m)/(2^n-m)) &gt; floor(3^n/2^n).
 * @author Gregory Morse
 */
public class A153725 extends LambdaSequence {

  /** Construct the sequence. */
  public A153725() {
    super(1, n -> {
      final Z f = new Q(Z.THREE.pow(n), Z.ONE.shiftLeft(n)).floor();
      return new Q(f.add(1).multiply(Z.ONE.shiftLeft(n)).subtract(Z.THREE.pow(n)), f).ceiling();
    });
  }
}
