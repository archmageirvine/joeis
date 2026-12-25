package irvine.oeis.a316;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A316436 Sum divided by GCD of the integer partition with Heinz number n &gt; 1.
 * @author Gregory Morse
 */
public class A316436 extends HeinzWords {

  /** Construct the sequence. */
  public A316436() {
    super(2, p -> p.length == 0 ? new Z[0] : new Z[] {Z.valueOf(Arrays.stream(p).asLongStream().sum() / Functions.GCD.l(p))});
  }
}
