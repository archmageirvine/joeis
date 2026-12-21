package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A277068 a(n) = gcd(s1, s2), where s1 is the sum of the odd numbers and s2 is the sum of the even numbers in the Collatz (3x+1)trajectory of n.
 * @author Gregory Morse
 */
public class A277068 extends LambdaSequence {

  /** Construct the sequence. */
  public A277068() {
    super(1, n -> {
      Z odd = Z.ONE;
      Z even = Z.ZERO;
      for (Z k = Z.valueOf(n); !k.isOne(); k = Functions.COLLATZ.z(k)) {
        if (k.isEven()) {
          even = even.add(k);
        } else {
          odd = odd.add(k);
        }
      }
      return odd.gcd(even);
    });
  }
}
