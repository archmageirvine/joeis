package irvine.oeis.a118;

import irvine.oeis.base.RomanNumeralSequence;

/**
 * A118098 Numbers that require three strokes when written in Roman numerals (excluding serifs). III IV VI IX XI LI XC CII CV CX CL.
 * @author Georg Fischer, Gregory Morse
 */
public class A118098 extends RomanNumeralSequence {

  /** Construct the sequence. */
  public A118098() {
    super((k, s) -> s.chars().map(c -> c == 'M' ? 4 : c == 'C' || c == 'I' ? 1 : 2).sum() == 3);
  }
}
