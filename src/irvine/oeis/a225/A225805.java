package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225805 Sort the digits of n into alphabetical order according their French name: The "French Obsessive Filer's Sequence".
 * @author Gregory Morse
 */
public class A225805 extends LambdaSequence {

  /** Construct the sequence. */
  public A225805() {
    super(0, n -> {
      final String order = "5289476310";
      final StringBuilder result = new StringBuilder();
      Long.toString(n).chars().map(order::indexOf).sorted().forEach(i -> result.append(order.charAt(i)));
      return new Z(result.toString());
    });
  }
}
