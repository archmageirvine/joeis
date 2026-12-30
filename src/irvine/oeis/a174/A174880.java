package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A174880 Decimal representation of the consonants and vowels in the American English name of n mapped to binary 1 and 0.
 * @author Gregory Morse
 */
public class A174880 extends LambdaSequence {

  /** Construct the sequence. */
  public A174880() {
    super(0, n -> new Z(English.SINGLETON.toRawText(Math.toIntExact(n)).replaceAll("[aeiou]", "0").replaceAll("[a-z]", "1"), 2));
  }
}
