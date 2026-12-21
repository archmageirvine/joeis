package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A166245 Numbers n such that the Collatz trajectory of n (iterate T(k)=k/2 if k is even, (3k+1)/2 if k is odd, A014682, starting at n and stopping if you reach 1) never exceeds n.
 * @author Gregory Morse
 */
public class A166245 extends FilterSequence {

  /** Construct the sequence. */
  public A166245() {
    super(1, new A000027(), n -> {
      Z x = n;
      while (!x.equals(Z.ONE)) {
        x = x.isEven() ? x.divide2() : Functions.COLLATZ.z(x).divide2();
        if (x.compareTo(n) > 0) {
          return false;
        }
      }
      return true;
    });
  }
}
