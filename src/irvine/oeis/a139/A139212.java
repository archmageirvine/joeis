package irvine.oeis.a139;

/**
 * A139212 Number of vowels in the preceding terms spelled out in French.
 * @author Gregory Morse
 */
public class A139212 extends A139121 {

  @Override
  protected int count(final String word) {
    return (int) word.chars().filter(c -> "aeiou\u00E9".indexOf(c) >= 0).count();
  }
}
