package irvine.oeis.a400;

import irvine.oeis.gf.GfSequence;

/**
 * A400824 Number of Type A palindromes of generation 1 (pairs of major star triples, PA(1)) in the level-n supertile of the Spectre tiling.
 * @author Gregory Morse
 */
public class A400824 extends GfSequence {

  /** Construct the sequence. */
  public A400824() {
    super(0, "(((2*(x^(3)))*(((3 - (16*x)) - (10*(x^(2)))) - (x^(3))))/(((1 - x)*((1 - (8*x)) + (x^(2))))*((1 - (4*x)) - (x^(2)))))");
  }
}
