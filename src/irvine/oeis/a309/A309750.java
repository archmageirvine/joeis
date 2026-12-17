package irvine.oeis.a309;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a005.A005589;
import irvine.oeis.a260.A260249;

/**
 * A309750 Number of letters in the English names of the months when the names are arranged in alphabetical order.
 * @author Georg Fischer
 */
public class A309750 extends FiniteSequence {

  /** Construct the sequence. */
  public A309750() {
    super(1, FINITE, Arrays.stream(new A260249().getInitTerms()).map(new A005589()::a).toArray(Z[]::new));
  }
}
